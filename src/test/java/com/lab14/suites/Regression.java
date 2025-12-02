package com.lab14.suites;

import org.junit.platform.suite.api.*;

@Suite
@SuiteDisplayName("Suite: Tests regresión")
@SelectPackages("com.lab14.models")
@IncludeTags("regression")

public class Regression {

 static {
        System.out.println("=== Cargando Suite Regression ===");
    }   
    
}
