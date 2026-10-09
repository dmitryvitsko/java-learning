import java.util.Comparator;
import java.util.Objects;
import java.util.Optional;

public class SearchService {
    private final Warehouse warehouse = new Warehouse();
    public final SRM srm = new SRM();

    public Optional<Candy> search(String candyName) {
        return warehouse.search(candyName)
                .or(() -> supplierSearch(candyName));
    }

    private Optional<Candy> supplierSearch(String candyName) {

        return srm.listSuppliers().stream()
                .map(str -> srm.getProduct(str, candyName))
                .filter(Objects::nonNull)
                .min(Comparator.comparingDouble(candy -> candy.price));
    }
}