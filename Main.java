public class Main {
    public static void main(String[] args) {
        MyBox<Integer> numberBox = new MyBox<>();
        numberBox.add(10);

        MyBox<Integer> secondNumberBox = new MyBox<>();
        secondNumberBox.add(20);

        MyBox<String> textBox = new MyBox<>();
        textBox.add("Hello");

        System.out.println("Число в первой коробке: " + numberBox.get());
        System.out.println("Коробка пуста: " + numberBox.isEmpty());
        System.out.println("Текст в коробке: " + textBox.get());

        Integer[] numbers = {1, 2, 3, 4, 5};
        String[] words = {"Java", "Python", "C++"};

        System.out.print("Массив чисел: ");
        MyBox.printArray(numbers);

        System.out.print("Массив слов: ");
        MyBox.printArray(words);

        System.out.println("Максимальное число: " +
                MyBox.findMax(numberBox, secondNumberBox));
    }
}
