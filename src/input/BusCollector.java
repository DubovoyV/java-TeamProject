package input;

import collection.ArrayCustomList;
import collection.CustomList;
import model.Bus;

import java.util.stream.Stream;

public class BusCollector {
    public CustomList<Bus> collectFromStream(Stream<Bus> stream) {
        CustomList<Bus> result = new ArrayCustomList<>();
        stream.forEach(result::add);
        return result;
    }
}
