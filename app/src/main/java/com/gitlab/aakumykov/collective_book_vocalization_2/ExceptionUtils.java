package com.gitlab.aakumykov.collective_book_vocalization_2;

public class ExceptionUtils {

    public static String getMessage(Throwable throwable) {
        String errorMsg = throwable.getMessage();
        return (null != errorMsg) ?
                errorMsg :
                throwable.getClass().getName();

    }
}
