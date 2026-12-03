package dev.gustavopere.rpgskilltree.runtime.compat.irons;

import dev.gustavopere.rpgskilltree.core.AttributeInvestmentBonuses.Benefit;
import java.util.List;
import java.util.Map;

/**
 * Exact-source Iron's Spells 'n Spellbooks native attribute contract for the audited releases
 * 1.21.1-3.16.3 and 1.21.1-3.16.4. The contract stays an exact allow-list: any other release is
 * unsupported and the dependent integrations fail closed.
 * No optional-provider implementation classes are referenced by this policy.
 *
 * <p>Evidence 3.16.3: iron431/irons-spells-n-spellbooks branch 1.21 at
 * e4056af90302d37eb1739f5ff05020b020e6e252
 * api/registry/AttributeRegistry.java and capabilities/magic/MagicManager.java.</p>
 *
 * <p>Evidence 3.16.4: same repository and branch at 3d6165c75f374e2924016201699f4aa1f573baea
 * (mod_version 1.21.1-3.16.4). Between the 3.16.3 bump (532c98dfa5b219f3927aca9b23d9042c00e767bb)
 * and that commit, AttributeRegistry changes only the {@code EntityAttributeModificationEvent}
 * handler (it skips attributes the entity type already has) and no attribute id changes;
 * MagicManager, api/events and api/spells are untouched. The exact-release runtime proof is the
 * provider-present GameTest lane in .github/workflows/irons-provider-contract.yml.</p>
 */
public final class IronsInvestmentAttributePolicy {
    /** Newest audited release; the one declared installed in the pack modlist. */
    public static final String SUPPORTED_VERSION = "1.21.1-3.16.4";

    private static final List<String> SUPPORTED_VERSIONS = List.of("1.21.1-3.16.3", SUPPORTED_VERSION);

    private static final Map<Benefit, String> TARGETS = Map.of(
        Benefit.INTELLIGENCE_MAX_MANA, "irons_spellbooks:max_mana",
        Benefit.INTELLIGENCE_MANA_REGEN, "irons_spellbooks:mana_regen",
        Benefit.INTELLIGENCE_SPELL_POWER, "irons_spellbooks:spell_power"
    );

    private IronsInvestmentAttributePolicy() {}

    public static boolean supportsVersion(String version) {
        return version != null && SUPPORTED_VERSIONS.contains(version);
    }

    public static List<String> supportedVersions() {
        return SUPPORTED_VERSIONS;
    }

    public static boolean operational(boolean providerLoaded, String providerVersion) {
        return providerLoaded && supportsVersion(providerVersion);
    }

    public static Map<Benefit, String> targets() {
        return TARGETS;
    }
}
