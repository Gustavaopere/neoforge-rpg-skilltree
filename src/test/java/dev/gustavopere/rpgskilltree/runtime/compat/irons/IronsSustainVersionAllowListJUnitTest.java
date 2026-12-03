package dev.gustavopere.rpgskilltree.runtime.compat.irons;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

/** Pure version allow-list checks; the reflective provider seam has its own test. */
final class IronsSustainVersionAllowListJUnitTest {
    @Test
    void onlyExactAuditedReleasesAreEligible() {
        assertEquals(List.of("1.21.1-3.16.3", "1.21.1-3.16.4"), IronsSustainVersionContract.SUPPORTED_RELEASES);
        assertEquals("1.21.1-3.16.4", IronsSustainVersionContract.SUPPORTED_RELEASE);
        assertTrue(IronsSustainVersionContract.supportsVersion("1.21.1-3.16.3"));
        assertTrue(IronsSustainVersionContract.supportsVersion("1.21.1-3.16.4"));
        assertFalse(IronsSustainVersionContract.supportsVersion("1.21.1-3.16.2"));
        assertFalse(IronsSustainVersionContract.supportsVersion("1.21.1-3.16.5"));
        assertFalse(IronsSustainVersionContract.supportsVersion("3.16.4"));
        assertFalse(IronsSustainVersionContract.supportsVersion("absent"));
        assertFalse(IronsSustainVersionContract.supportsVersion(""));
        assertFalse(IronsSustainVersionContract.supportsVersion(null));
    }

    @Test
    void sustainAndInvestmentContractsAcceptTheSameReleases() {
        assertEquals(
            IronsInvestmentAttributePolicy.supportedVersions(),
            IronsSustainVersionContract.SUPPORTED_RELEASES,
            "both Iron's contracts must be requalified together"
        );
    }
}
