package com.lab14.suites;

import org.junit.platform.suite.api.*;

@Suite
@SuiteDisplayName("Suite: Tests Critical")
@SelectPackages("com.lab14.models")
@IncludeTags("critical")

public class Critical {

    static {
        System.out.println("=== Cargando Suite Critical ===");
    }
    
}
