package karaoke.util;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileHelper {

    // Ghi danh sách object ra file
    public static <T> void write(String fileName, List<T> dataList) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(dataList);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Đọc danh sách object từ file
    @SuppressWarnings("unchecked")
    public static <T> List<T> read(String fileName) {
        List<T> dataList = new ArrayList<>();
        File file = new File(fileName);

        if (!file.exists()) {
            return dataList;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            dataList = (List<T>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return dataList;
    }
}
