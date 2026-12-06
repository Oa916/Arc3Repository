import com.google.gson.*;
import java.lang.reflect.Type;

public class CombatantDeserializer implements JsonDeserializer<Combatant> {

    // Create a plain Gson instance to avoid recursive calls to this deserializer
    private final Gson plainGson = new Gson();

    @Override
    public Combatant deserialize(JsonElement json, Type typeOfT,
                                 JsonDeserializationContext context)
            throws JsonParseException {

        JsonObject object = json.getAsJsonObject();
        String type = object.get("type").getAsString();

        switch (type) {
            case "Boss Nob":
                return plainGson.fromJson(json, BossNob.class);

            case "Boy":
                return plainGson.fromJson(json, Boy.class);

            case "Space Marine Lieutenant":
                return plainGson.fromJson(json, SpaceMarineLieutenant.class);

            case "Space Marine":
                return plainGson.fromJson(json, SpaceMarine.class);

            case "Cadian Shock Trooper":
                return plainGson.fromJson(json, CadianShockTrooper.class);

            case "LemanRussBattleTank":
                return plainGson.fromJson(json, LemanRussBattleTank.class);

            default:
                throw new JsonParseException("Unknown combatant type: " + type);
        }
    }
}