package dev.gustavopere.volcanoes.compat.rns;

import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Guards the removal of executable script deployment from both acceptance paths. */
final class RnsKubeJsOwnershipTemplateContractTest {
    @Test
    void nativeAcceptanceNeverInstallsRemovedCompanionsOrDeploysStartupScripts() throws Exception {
        for (String file : new String[]{
                ".github/workflows/volcanoes-rns-hydrothermal-acceptance.yml",
                ".github/workflows/volcanoes-full-pack-compatibility-acceptance.yml",
                ".github/scripts/volcanoes/install_full_pack_acceptance.sh"}) {
            String source = Files.readString(Path.of(file)).toLowerCase(java.util.Locale.ROOT);
            assertFalse(source.contains("kubejs"), file);
            assertFalse(source.contains("rhino"), file);
            assertFalse(source.contains("lychee"), file);
            assertFalse(source.contains("better-advanced-tooltips"), file);
        }
        for (String file : new String[]{
                "integration-templates/kubejs/startup_scripts/volcanoes_rns_worldgen.js",
                "integration-templates/volcanoes/kubejs/startup_scripts/volcanoes_rns_worldgen.js"}) {
            String source = Files.readString(Path.of(file));
            assertTrue(source.lines().allMatch(line -> line.isBlank() || line.startsWith("//")),
                    "retired script path must contain only a provenance marker: " + file);
        }
    }
}
