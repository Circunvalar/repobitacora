package com.bitacora.web;

import io.quarkus.runtime.StartupEvent;
import jakarta.enterprise.event.Observes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.jboss.logging.Logger;

import java.util.Map;

/** Versión del programa (la del pom.xml), para que el usuario confirme que tiene la última. */
@Path("/api/version")
@Produces(MediaType.APPLICATION_JSON)
public class VersionRecurso {

    private static final Logger LOG = Logger.getLogger(VersionRecurso.class);

    @ConfigProperty(name = "quarkus.application.version", defaultValue = "?")
    String version;

    void alIniciar(@Observes StartupEvent e) {
        LOG.infof("==== Bitácora Digital versión %s ====", version);
    }

    @GET
    public Map<String, String> version() {
        return Map.of("version", version);
    }
}
