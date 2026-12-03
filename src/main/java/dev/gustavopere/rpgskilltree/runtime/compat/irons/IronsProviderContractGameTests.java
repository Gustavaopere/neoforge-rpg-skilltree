package dev.gustavopere.rpgskilltree.runtime.compat.irons;

import com.mojang.logging.LogUtils;
import dev.gustavopere.rpgskilltree.runtime.compat.OptionalIntegrations;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;
import org.slf4j.Logger;

/**
 * Provider-present proof that a loaded Iron's release is inside the audited allow-list and that the
 * reflective sustain seam resolves against the real provider JAR. Without the provider the test is
 * a no-op, so ordinary provider-free runs keep covering optional classloading.
 *
 * <p>Unlike the other Iron's GameTests, which return early when the release is unsupported, this
 * one fails: a provider-present lane that loads an unaudited release must not pass vacuously.</p>
 */
// Sonar S2187 expects JUnit; these methods execute as NeoForge @GameTest.
@SuppressWarnings("java:S2187")
@GameTestHolder("rpgskilltree")
@PrefixGameTestTemplate(false)
public final class IronsProviderContractGameTests {
    private static final Logger LOGGER = LogUtils.getLogger();

    private IronsProviderContractGameTests() {}

    @GameTest(template = "foundation_empty")
    public static void loadedReleaseIsAuditedAndSustainSeamResolves(GameTestHelper helper) {
        if (!OptionalIntegrations.isLoaded(OptionalIntegrations.Provider.IRONS_SPELLBOOKS)) {
            helper.succeed();
            return;
        }
        String version = OptionalIntegrations.version(OptionalIntegrations.Provider.IRONS_SPELLBOOKS);
        helper.assertTrue(
            IronsInvestmentAttributePolicy.operational(true, version),
            "Iron's release " + version + " is loaded but outside the investment attribute allow-list "
                + IronsInvestmentAttributePolicy.supportedVersions()
        );
        helper.assertTrue(
            IronsSustainVersionContract.supportsVersion(version),
            "Iron's release " + version + " is loaded but outside the sustain allow-list "
                + IronsSustainVersionContract.SUPPORTED_RELEASES
        );
        helper.assertTrue(
            IronsSustainVersionContract.runtimeContractPresent(),
            "Iron's " + version + " must expose SpellDamageSource.spell() and getLifestealPercent()"
        );
        // Stable marker consumed by scripts/verify-irons-provider-runtime.py to prove non-vacuous execution.
        LOGGER.info("Iron's provider contract OPERATIONAL: irons_spellbooks {}", version);
        helper.succeed();
    }
}
