package dev.gustavopere.volcanoes.compat.rns;

import dev.gustavopere.volcanoes.VolcanoesMod;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

/** Regression for the formerly script-gated RNS projection surface. */
@GameTestHolder(VolcanoesMod.MOD_ID)
@PrefixGameTestTemplate(false)
public final class RnsKubeJsOwnershipDiagnosticsGameTests {
    private RnsKubeJsOwnershipDiagnosticsGameTests() {
    }

    @GameTest(template = "eruption_runtime_empty", timeoutTicks = 80)
    public static void exactHostExposesNativeProjectionWithoutScriptMods(GameTestHelper helper) {
        if (!ModList.get().isLoaded(RnsCompat.MOD_ID)) {
            helper.assertTrue(!Boolean.parseBoolean(System.getenv("VOLCANOES_RNS_ACCEPTANCE")),
                    "exact-host acceptance must actually load RNS");
            helper.succeed();
            return;
        }
        for (String removedMod : new String[]{"kubejs", "rhino", "lychee"}) {
            helper.assertTrue(!ModList.get().isLoaded(removedMod),
                    "native acceptance must run without " + removedMod);
        }
        helper.assertTrue(RnsHostIntegration.scannableProjectedIds(helper.getLevel())
                        .containsAll(RnsCompat.projectedDepositIds()),
                "Cu/Fe/Au must be scannable through the live RNS deposit specs");
        helper.assertTrue(RnsHostIntegration.projectionReady(helper.getLevel()),
                "native scanner readiness must authorize the projection");
        helper.succeed();
    }
}
