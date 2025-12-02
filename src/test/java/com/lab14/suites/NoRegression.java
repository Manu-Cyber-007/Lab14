package com.lab14.suites;

import org.junit.platform.suite.api.*;

@Suite
@SuiteDisplayName("Suite: Tests sin regresión")
@SelectPackages("com.lab14.models")
@ExcludeTags("regression")

public class NoRegression {

    static {
        System.out.println("=== Cargando Suite No Regression ===");
    }
}