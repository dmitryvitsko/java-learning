public class Practikum {
    public static void main(String[] args) {
        SearchService searchService = new SearchService();

        searchService.search("Африка").ifPresentOrElse(
                candy -> System.out.println("Товар \"" + candy.name +
                        "\" доступен в количестве " + candy.amount +
                        " кг по цене " + candy.price + " руб за кг"),
                () -> System.out.println("Данный товар не найден.")
        );
    }
}