package com.lab14.suites;

import org.junit.platform.suite.api.*;

@Suite
@SuiteDisplayName("Suite: Tests Smoke")
@SelectPackages("com.lab14.models")
@IncludeTags("smoke")

public class Smoke {

    static {
        System.out.println("=== Cargando Suite Critical ===");
    }
    
}
