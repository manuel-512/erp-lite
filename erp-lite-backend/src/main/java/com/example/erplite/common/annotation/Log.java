package com.example.erplite.common.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ ElementType.PARAMETER, ElementType.METHOD })
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface Log {

    /**
     * Module Title
     */
    String title() default "";

    /**
     * Business Type
     */
    BusinessType businessType() default BusinessType.OTHER;

    /**
     * Is Save Request Params
     */
    boolean isSaveRequestData() default true;

    /**
     * Is Save Response Data
     */
    boolean isSaveResponseData() default true;
}
