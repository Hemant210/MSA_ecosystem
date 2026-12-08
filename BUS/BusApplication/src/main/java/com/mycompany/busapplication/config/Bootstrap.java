package com.mycompany.busapplication.config;

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;
import jakarta.annotation.security.DeclareRoles;
import org.eclipse.microprofile.auth.LoginConfig;

@ApplicationPath("rest")
@LoginConfig(authMethod = "MP-JWT")
@DeclareRoles({"TRAVELLER"})
public class Bootstrap extends Application {
}
