package dev.gustavopere.rpgskilltree.api;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import net.minecraft.server.level.ServerPlayer;
import org.junit.jupiter.api.Test;

/**
 * Consumer contract for Black Arcana's {@code ReflectiveRpgSkillTreeBridge}.
 *
 * <p>Black Arcana cannot depend on this mod at compile time (it is unpublished), so it reaches the
 * classes below by name and signature. Neither repository otherwise notices when one side drifts:
 * Black Arcana's own tests run against stand-ins, and this mod does not know it has a consumer.
 * Each assertion mirrors one reflective lookup in that bridge, as audited against Black Arcana main
 * 25ef3c48. A failure here means the bridge would fail closed in the pack, so change the bridge and
 * this test together, or bump the public contract version deliberately.</p>
 *
 * <p>The quest API and snapshot assertions serve the bridge branch
 * feat/rpg-bridge-public-query-contract, which was not merged when this test was written; the other
 * assertions cover the lookups already present on Black Arcana main.</p>
 */
final class BlackArcanaBridgeConsumerContractJUnitTest {
    private static final String ROOT = "dev.gustavopere.rpgskilltree.";

    @Test
    void questApiExposesContractVersionOneAndAStaticQuery() throws ReflectiveOperationException {
        Class<?> api = type("api.RpgQuestProgressionApi");

        Field version = api.getField("CONTRACT_VERSION");
        assertTrue(Modifier.isStatic(version.getModifiers()), "CONTRACT_VERSION must be static");
        assertEquals(int.class, version.getType());
        assertEquals(
            1,
            version.getInt(null),
            "Black Arcana audited quest contract version 1; raise it there before changing it here");

        Method query = api.getMethod("query", ServerPlayer.class);
        assertPublicStatic(query);
        assertEquals(type("core.QuestProgressionSnapshot"), query.getReturnType());
    }

    @Test
    void questSnapshotExposesCoreSnapshotAndMasteryExperienceAsStringToLong() throws ReflectiveOperationException {
        Class<?> snapshot = type("core.QuestProgressionSnapshot");

        Method core = snapshot.getMethod("core");
        assertPublicInstance(core);
        assertEquals(type("core.CoreProgressionQuerySnapshot"), core.getReturnType());

        Method mastery = snapshot.getMethod("masteryExperience");
        assertPublicInstance(mastery);
        assertEquals(Map.class, mastery.getReturnType());
        Type generic = mastery.getGenericReturnType();
        assertTrue(generic instanceof ParameterizedType, "masteryExperience() must stay a parameterized Map");
        assertEquals(
            List.of(String.class, Long.class),
            List.of(((ParameterizedType) generic).getActualTypeArguments()));
    }

    @Test
    void coreSnapshotExposesLevelAndAttributeRanks() throws ReflectiveOperationException {
        Class<?> core = type("core.CoreProgressionQuerySnapshot");

        Method level = core.getMethod("level");
        assertPublicInstance(level);
        assertEquals(long.class, level.getReturnType());

        Method ranks = core.getMethod("attributeRanks");
        assertPublicInstance(ranks);
        assertEquals(type("core.AttributeRanks"), ranks.getReturnType());
    }

    @Test
    void attributeRanksAreReadableByEnumIdWithASerializedName() throws ReflectiveOperationException {
        Class<?> id = type("core.AttributeId");
        assertTrue(id.isEnum(), "Black Arcana enumerates AttributeId constants");

        Method serialized = id.getMethod("serializedId");
        assertPublicInstance(serialized);
        assertEquals(String.class, serialized.getReturnType());

        Method rank = type("core.AttributeRanks").getMethod("rank", id);
        assertPublicInstance(rank);
        assertEquals(long.class, rank.getReturnType());
    }

    @Test
    void hazardQueryEntryPointIsTheReadOnlyCoreProjection() throws ReflectiveOperationException {
        Method query = type("runtime.CorePlayerProgressionRuntime").getMethod("queryProgression", ServerPlayer.class);

        assertPublicStatic(query);
        assertEquals(type("core.CoreProgressionQuerySnapshot"), query.getReturnType());
    }

    @Test
    void masteryAwardEntryPointAndRecordShapeAreStable() throws ReflectiveOperationException {
        Method award = type("runtime.PlayerProgressionRuntime").getMethod(
            "awardMastery",
            ServerPlayer.class,
            Collection.class);
        assertPublicStatic(award);

        Constructor<?> constructor = type("core.MasteryAward").getConstructor(String.class, int.class, String.class);
        assertTrue(Modifier.isPublic(constructor.getModifiers()), "MasteryAward(String, int, String) must stay public");
    }

    private static Class<?> type(String relativeName) throws ClassNotFoundException {
        return Class.forName(ROOT + relativeName, false, BlackArcanaBridgeConsumerContractJUnitTest.class.getClassLoader());
    }

    private static void assertPublicStatic(Method method) {
        assertTrue(Modifier.isPublic(method.getModifiers()), method + " must be public");
        assertTrue(Modifier.isStatic(method.getModifiers()), method + " must be static");
    }

    private static void assertPublicInstance(Method method) {
        assertTrue(Modifier.isPublic(method.getModifiers()), method + " must be public");
        assertFalse(Modifier.isStatic(method.getModifiers()), method + " must be an instance method");
    }
}
