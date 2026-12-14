package io.capawesome.capacitorjs.plugins.libsql;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

public class LibsqlHelper {

    @NonNull
    public static List<Object> createValuesFromJSONArray(@NonNull JSONArray array) throws JSONException {
        List<Object> values = new ArrayList<>();
        for (int i = 0; i < array.length(); i++) {
            // libsql binds only a Java null as SQL NULL and rejects the JSONObject.NULL marker.
            values.add(array.isNull(i) ? null : array.get(i));
        }
        return values;
    }
}
