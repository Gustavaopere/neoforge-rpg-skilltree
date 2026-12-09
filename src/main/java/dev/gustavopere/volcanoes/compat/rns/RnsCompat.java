package dev.gustavopere.volcanoes.compat.rns;

import dev.gustavopere.volcanoes.geology.DepositRegistry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.neoforged.fml.ModList;

import java.util.Objects;
import java.util.Optional;
import java.util.Set;

/** Exact-version and projection-readiness policy for the optional Create: Rock & Stone adapter. */
public final class RnsCompat {
    public static final String MOD_ID = "create_rns";
    public static final String SUPPORTED_VERSION = "1.3.1-1.21.1-6";

    /**
     * RNS families for which Volcanoes can expose already-physical hydrothermal bodies as custom
     * prospecting locations. These IDs do not transfer native RNS worldgen ownership.
     */
    private static final Set<ResourceLocation> PROJECTED_DEPOSITS = Set.of(
            id("deposit_copper"),
            id("deposit_iron"),
            id("deposit_gold"));

    private RnsCompat() {
    }

    public static Optional<RnsDepositLifecycleBridge> installIfAvailable(
            ServerLevel level,
            DepositRegistry registry
    ) {
        Objects.requireNonNull(level, "level");
        Objects.requireNonNull(registry, "registry");
        try {
            String rnsVersion = loadedVersion(MOD_ID).orElse(null);
            if (decide(rnsVersion != null, rnsVersion, false) == InstallDecision.ABSENT
                    || !Objects.equals(SUPPORTED_VERSION, rnsVersion)) {
                return Optional.empty();
            }

            boolean projectionReady = RnsHostIntegration.projectionReady(level);
            if (decide(true, rnsVersion, projectionReady) != InstallDecision.ACTIVE) {
                return Optional.empty();
            }
            return RnsHostIntegration.install(level, registry);
        } catch (RuntimeException | LinkageError optionalHostFailure) {
            return Optional.empty();
        }
    }

    public static InstallDecision decide(boolean modLoaded, String actualVersion, boolean projectionReady) {
        if (!modLoaded) {
            return InstallDecision.ABSENT;
        }
        if (!Objects.equals(SUPPORTED_VERSION, actualVersion)) {
            return InstallDecision.VERSION_MISMATCH;
        }
        if (!projectionReady) {
            return InstallDecision.OWNERSHIP_NOT_READY;
        }
        return InstallDecision.ACTIVE;
    }

    /** Only the live RNS scanner contract can authorize a projection. Native worldgen remains
     * entirely owned by RNS and its active datapacks; no script selection or pack rewrite occurs. */
    static boolean projectionReady(Set<ResourceLocation> scannable) {
        Objects.requireNonNull(scannable, "scannable");
        return scannable.containsAll(PROJECTED_DEPOSITS);
    }

    static Set<ResourceLocation> projectedDepositIds() {
        return PROJECTED_DEPOSITS;
    }

    private static Optional<String> loadedVersion(String modId) {
        return ModList.get().getModContainerById(modId)
                .map(container -> container.getModInfo().getVersion().toString());
    }

    private static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }

    public enum InstallDecision {
        ABSENT,
        VERSION_MISMATCH,
        OWNERSHIP_NOT_READY,
        ACTIVE
    }
}
