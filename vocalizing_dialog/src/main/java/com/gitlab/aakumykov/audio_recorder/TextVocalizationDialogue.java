package com.gitlab.aakumykov.audio_recorder;

import android.app.Dialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.Observer;

import com.github.aakumykov.audio_recorder_service.AudioRecorderService;
import com.github.aakumykov.audio_recorder_service.eServiceState;
import com.gitlab.aakumykov.audio_recorder.databinding.DialogueRecordingBinding;
import com.gitlab.aakumykov.audio_recorder.recording_events.AudioRecordCancelledEvent;
import com.gitlab.aakumykov.audio_recorder.recording_events.AudioRecordCompleteEvent;

import org.greenrobot.eventbus.EventBus;

import java.util.Optional;

/**
 * Диалог озвучки текста, отображающий текст и органы управления записью звука.
 */
public class TextVocalizationDialogue
        extends DialogFragment
        implements ServiceConnection, CancelDialogue.Callbacks
{
    public static final String TAG = TextVocalizationDialogue.class.getSimpleName();

    private DialogueRecordingBinding mViewBinding;

    private Intent mServiceIntent;
    @Nullable private AudioRecorderService mAudioRecorderService;

    private static final String CANCEL_DIALOGUE_TAG = "CANCEL_DIALOGUE";
    private CancelDialogue mCancelDialogue;

    private static final String VOCALIZED_TEXT = "VOCALIZED_TEXT";
    private String mVocalizedText;

    private static final String FILE_NAME = "FILE_NAME";
    private String mFileName;

    public static final String IS_COMPLETE = "IS_COMPLETE";
    private boolean mIsComplete = false;

    private EventBus mEventBus;


    /**
     * Конструктор по умолчанию. Используется системой для воссоздания диалога
     * после поворота экрана. НЕ ПРЕДНАЗНАЧЕН ДЛЯ "РУЧНОГО" ИСПОЛЬЗОВАНИЯ.
     */
    public TextVocalizationDialogue() {
        commonPreparations();
    }

    /**
     *
     * @param fileNameBase Уникальная строка, на основе которой будет создано имя файла,
     *                     в который будут записаны аудио-данные.
     * @param vocalizedText Озвучиваемый текст для отображения в диалоге озвучки.
     */
    public TextVocalizationDialogue(@NonNull String fileNameBase, @NonNull String vocalizedText) {
        super();

        commonPreparations();

        mFileName = fileNameBase;
        mVocalizedText = vocalizedText;
    }

    private void commonPreparations() {

        mEventBus = EventBus.getDefault();
        setCancelable(false);
    }


    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        prepareViewBinding();

        prepareFileName();

        restoreInstanceState(savedInstanceState);

        restoreInterfaceState();

        connectCancelDialogue();

        displayVocalizedText();

        prepareServiceIntent();

        bindToService(0);
    }

    @Override
    public void onDestroy() {

        mEventBus.unregister(this);
        super.onDestroy();
    }

    @NonNull @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        return new AlertDialog.Builder(getContext())
                .setView(mViewBinding.getRoot())
                .create();
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);

        outState.putString(VOCALIZED_TEXT, mVocalizedText);
        outState.putString(FILE_NAME, mFileName);
        outState.putBoolean(IS_COMPLETE, mIsComplete);
    }


    @Override
    public void onServiceConnected(ComponentName name, IBinder service) {

        mAudioRecorderService = ((AudioRecorderService.Binder) service).getService();

        mAudioRecorderService.getServiceStateLiveData().observe(this, new Observer<eServiceState>() {
            @Override
            public void onChanged(eServiceState serviceState) {
                onServiceStateChanged(serviceState);
            }
        });
    }

    @Override
    public void onServiceDisconnected(ComponentName name) {
        mAudioRecorderService = null;
    }


    @Override
    public void onRecordingCancelConfirmed() {

        stopRecordingService();

        mEventBus.post(new AudioRecordCancelledEvent());

        dismiss();
    }


    private void prepareViewBinding() {

        mViewBinding = DialogueRecordingBinding.inflate(requireActivity().getLayoutInflater());

        mViewBinding.startButton.setOnClickListener(this::onStartButtonClicked);
        mViewBinding.saveButton.setOnClickListener(this::onSaveButtonClicked);
        mViewBinding.statusTextView.setOnClickListener(this::onStartButtonClicked);
        mViewBinding.closeWidget.setOnClickListener(this::onCloseButtonClicked);
    }

    private void prepareServiceIntent() {

        mServiceIntent = new Intent(requireActivity(), AudioRecorderService.class);

        mServiceIntent.putExtra(
                AudioRecorderService.EXTRA_FILE_NAME,
                mFileName
        );
    }

    private void prepareFileName() {
        mFileName = getAppContext().getFilesDir() + "/" + mFileName + ".3gp";
    }

    private void displayVocalizedText() {
        mViewBinding.vocalizedTextView.setText(mVocalizedText);
    }

    private void restoreInstanceState(@Nullable Bundle savedInstanceState) {

        if (null != savedInstanceState) {

            if (savedInstanceState.containsKey(FILE_NAME))
                mFileName = savedInstanceState.getString(FILE_NAME);

            if (savedInstanceState.containsKey(VOCALIZED_TEXT))
                mVocalizedText = savedInstanceState.getString(VOCALIZED_TEXT);

            if (savedInstanceState.containsKey(IS_COMPLETE))
                mIsComplete = savedInstanceState.getBoolean(IS_COMPLETE);

        }
    }

    private void restoreInterfaceState() {
        mViewBinding.saveButton.setVisibility(
                (mIsComplete) ? View.VISIBLE : View.GONE
        );
    }


    // Кнопка начала и остановки записи
    private void onStartButtonClicked(View view) {

        if (null == mAudioRecorderService)
            startRecordingService(100);
        else
            stopRecordingService();
    }

    // Кнопка сохранения записи
    private void onSaveButtonClicked(View view) {

        mEventBus.post(new AudioRecordCompleteEvent(mFileName));

        dismiss();
    }

    // Кнопка закрытия диалога записи
    private void onCloseButtonClicked(View view) {

        if (null == mAudioRecorderService || !mAudioRecorderService.isRecordingNow()) {
            dismiss();
        }
        else {
            showCloseConfirmationDialogue();
        }
    }

    private void showCloseConfirmationDialogue() {

        mCancelDialogue.show(
                requireActivity().getSupportFragmentManager(),
                CANCEL_DIALOGUE_TAG
        );
    }


    private void startRecordingService(int bindingRetryDelayMillis) {

        getTheContext().ifPresent(
                context -> context.startService(mServiceIntent)
        );

        bindToService(bindingRetryDelayMillis);
    }

    private void stopRecordingService() {

        getTheContext().ifPresent(
                context -> context.stopService(mServiceIntent)
        );
    }


    private void bindToService(int bindingRetryDelayMillis) {

        bindToServiceReal();

        requireActivity().getWindow().getDecorView().postDelayed(
                () -> {
                    if (null == mAudioRecorderService) {
                        bindToServiceReal();
                    }
                },
                bindingRetryDelayMillis
        );
    }

    private void bindToServiceReal() {

        getTheContext().ifPresent(context -> {
            context.bindService(mServiceIntent, TextVocalizationDialogue.this,0);
        });
    }


    private void onServiceStateChanged(eServiceState serviceState) {

        changeMainButtonState(serviceState);
        showHideSaveButton(serviceState);
    }

    private void changeMainButtonState(eServiceState serviceState) {

        int stateResourceId = -1;

        switch (serviceState) {
            case INITIAL:
                stateResourceId = R.string.RECORDING_SERVICE_initial_state;
                break;
            case RUNNING:
                stateResourceId = R.string.RECORDING_SERVICE_running_state;
                break;
            case STOPPED:
                stateResourceId = R.string.RECORDING_SERVICE_stopped_state;
                break;
            default:
                throw new IllegalArgumentException("Неизвестное значение serviceState: "+serviceState);
        }

        int imageResourceId = (eServiceState.RUNNING.equals(serviceState)) ?
                R.drawable.ic_baseline_pause_24 :
                R.drawable.ic_baseline_mic_24;

        mViewBinding.startButton.setImageResource(imageResourceId);

        mViewBinding.statusTextView.setText(stateResourceId);
    }

    private void showHideSaveButton(eServiceState serviceState) {

        switch (serviceState) {
            case STOPPED:
                mViewBinding.saveButton.setVisibility(View.VISIBLE);
                mIsComplete = true;
                break;

            case INITIAL:
            case RUNNING:
                mViewBinding.saveButton.setVisibility(View.GONE);
                mIsComplete = false;
                break;
        }
    }

    private void triggerCallback(eServiceState serviceState) {

        switch (serviceState) {

            case INITIAL:
                // ничего не делаю
                break;

            case RUNNING:
                break;

            case STOPPED:
                break;

            default:
                throw new IllegalArgumentException("Неизвестное значение serviceState: "+serviceState);
        }
    }

    private Optional<Context> getTheContext() {
        return Optional.ofNullable(getContext());
    }

    @NonNull
    private Context getAppContext() {
        return requireActivity().getApplicationContext();
    }

    private void connectCancelDialogue() {

        mCancelDialogue = (CancelDialogue) requireActivity()
                .getSupportFragmentManager().findFragmentByTag(CANCEL_DIALOGUE_TAG);

        if (null == mCancelDialogue)
            mCancelDialogue = new CancelDialogue();

        mCancelDialogue.setCallbacks(this);
    }
}
