package main.java.conversor;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.FileReader;
import java.lang.reflect.Type;
import java.util.List;

public class CurrencyLoader {
    private static final Gson GSON = new Gson();

    public static List<Currency> loadFromJson(String filePath) {
        try {
            Type listType = new TypeToken<List<Currency>>() {
            }.getType();
            FileReader reader = new FileReader(filePath);
            List<Currency> list = GSON.fromJson(reader, listType);
            reader.close();
            return list;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
