import java.util.HashMap;
import java.util.Map;

public class Task_4 {
    // Создадим хеш-таблицу для хранения заказов.
    // В качестве ключа будет имя клиента.
    // В качестве значения — количество заказов от этого клиента.
    private Map<String, Integer> orders = new HashMap<>();

    public static void main(String[] args) {
        Task_4 pizzeria = new Task_4();
        pizzeria.openPizzeria();
        pizzeria.printStatistics();
    }

    // Начинаем принимать заказы! 🍕
    private void openPizzeria() {
        newOrder("Леонардо");
        newOrder("Донателло");
        newOrder("Рафаэль");
        newOrder("Леонардо");
        newOrder("Микеланджело");
        newOrder("Шреддер");
        newOrder("Донателло");
    }

    private void newOrder(String clientName) {
        // Сохраните новый заказ в хеш-таблицу. При обновлении счётчика заказов
        // не забудьте учесть заказы, которые уже были сделаны ранее.
        orders.put(clientName, orders.getOrDefault(clientName, 0) + 1);
    }

    private void printStatistics() {
        // Выведите собранную статистику в консоль и посчитайте общее количество заказов.
        //
        // Формат для вывода данных в консоль:
        //     Заказов от Микеланджело: 15
        //     Заказов от Леонардо: 4
        //     Всего заказов: 19
        String resultText = "";
        int totalOrders = 0;
        for (var item : orders.entrySet()) {
            resultText += ("Заказов от " + item.getKey() + ": " + item.getValue() + "\n");
            totalOrders += item.getValue();
        }
        System.out.println(resultText + "Всего заказов: " + totalOrders);
    }
}
