import java.util.List;
import java.util.stream.Collectors;

public class ListConverter {

    public void convertList(List<String> items, String label) {
        List<String> upperCaseItems = toUpper(items);

        System.out.println(label + "（大文字変換）: " + upperCaseItems);
    }

    private List<String> toUpper(List<String> list) {
        return list.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        ListConverter converter = new ListConverter();

        List<String> users = List.of("harry", "ron", "hermione");
        List<String> orders = List.of("order123", "order456", "order789");

        converter.convertList(users, "ユーザー名");
        converter.convertList(orders, "注文情報");
    }
}
