package dev.gustavopere.volcanoes.compat.rns;

import com.bmaster.createrns.content.deposit.spec.DepositSpecLookup;
import dev.gustavopere.volcanoes.geology.DepositRegistry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.levelgen.structure.Structure;

import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

/** Exact RNS implementation resolved only after the optional host/version gate passes. */
final class RnsHostIntegration {
    private RnsHostIntegration() {
    }

    /**
     * Reads the live RNS scanner and structure registry rather than a startup script builder.
     * RNS owns native deposit generation and frequency packs. Volcanoes never changes them.
     * A registered structure must also have a scanner icon which resolves back to that structure
     * in this dimension; a disabled or missing spec must not become a synthetic projection.
     */
    static boolean projectionReady(ServerLevel level) {
        return RnsCompat.projectionReady(scannableProjectedIds(level));
    }

    static Set<ResourceLocation> scannableProjectedIds(ServerLevel level) {
        Objects.requireNonNull(level, "level");
        var structures = level.registryAccess().registryOrThrow(Registries.STRUCTURE);
        Set<ResourceLocation> scannable = new LinkedHashSet<>();
        for (ResourceLocation id : RnsCompat.projectedDepositIds()) {
            ResourceKey<Structure> key = ResourceKey.create(Registries.STRUCTURE, id);
            if (!structures.containsKey(id)) {
                continue;
            }
            var icon = DepositSpecLookup.getScannerIcon(level.registryAccess(), key);
            if (icon != null && !icon.isEmpty()
                    && key.equals(DepositSpecLookup.getStructureKey(level, icon.getItem()))) {
                scannable.add(id);
            }
        }
        return Set.copyOf(scannable);
    }

    static Optional<RnsDepositLifecycleBridge> install(ServerLevel level, DepositRegistry registry) {
        Objects.requireNonNull(level, "level");
        Objects.requireNonNull(registry, "registry");
        if (!projectionReady(level)) {
            return Optional.empty();
        }

        RnsDepositLifecycleBridge bridge = new RnsDepositLifecycleBridge(
                new RnsHostDepositProjectionWriter(level));
        if (!registry.registerLifecycleSink(bridge)) {
            return Optional.empty();
        }
        return Optional.of(bridge);
    }
}
