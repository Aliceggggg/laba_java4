import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class main {
    public static void main(String[] args) {
        check check = new check();

        Scanner scanner = new Scanner(System.in);
        System.out.print("\nЧто интересует: ");
        String choice_str = scanner.next();
        int choice = check.CheckInt(choice_str);
        scanner.nextLine();

        switch(choice) {
            case 1 -> {
                System.out.print("Задание №1.1\n");

                System.out.print ("Введите предмет: ");
                String item1 = check.CheckString(scanner.next());
                scanner.nextLine();

                System.out.print ("Введите ещё один: ");
                String item2 = check.CheckString(scanner.next());
                scanner.nextLine();

                Box<String> box1 = new Box<>();

                System.out.print("Заполненность коробки: " + box1.isEmpty() + "\n");

                box1.putItem(item1);
                // box1.putItem(item2);

                System.out.print("Возьмём предмет: " + box1.takeItem() + "\n");
                // box1.takeItem();

                Box<Integer> box2 = new Box<>();
                box2.putItem(3);
                System.out.print("Возьмём предмет: " + box2.takeItem() + "\n");
            }
            case 2 -> {
                System.out.print("Задание №1.2\n");

                Store<Integer> store1 = new Store<>();
                System.out.print("Значение хранилища №1: " + store1.getThingAlternative(0) + "\n");

                Store<Integer> store2 = new Store<>(99);
                System.out.print("Значение хранилища №2: " + store2.getThingAlternative(-1) + "\n");

                Store<String> store3 = new Store<>();
                System.out.print("Значение хранилища №3: " + store3.getThingAlternative("default") + "\n");

                Store<String> store4 = new Store<>("hello");
                System.out.print("Значение хранилища №4: " + store4.getThingAlternative("hello world") + "\n");
            }
            case 3 -> {
                System.out.print("Задание №2.3\n");

                Box Box = new Box();
                Box<Point> Box1 = new Box<>();
                Box<Object> Box2 = new Box<>();

                Box.putPoint(Box1);
                Box.putPoint(Box2);
            }
            case 4 -> {
                System.out.print("Задание №3.1\n");
                Metod Metod = new Metod();

                List<String> str = Arrays.asList("qwerty", "asdfg", "zx");
                List<Integer> str2 = Metod.transform(str, s -> s.length());
                System.out.println("Длины строк: " + str2);

                List<Integer> int1 = Arrays.asList(1,-3,7);
                List<Integer> int2 = Metod.transform(int1, s -> s*-1);
                System.out.println("Противоположное число: " + int2);

                System.out.print("По сколько элементов в каждом массиве: ");
                int n = check.CheckInt(scanner.nextLine());

                int[] arr1 = new int[n];
                System.out.println("\nЗаполнение массива №1: ");
                for (int i = 0; i < n; i++) {
                    System.out.print("Введите " + (i + 1) + " элемент: ");
                    arr1[i] = check.CheckIntWithNegative(scanner.nextLine());
                }

                int[] arr2 = new int[n];
                System.out.println("\nЗаполнение массива №2: ");
                for (int i = 0; i < n; i++) {
                    System.out.print("Введите " + (i + 1) + " элемент: ");
                    arr2[i] = check.CheckIntWithNegative(scanner.nextLine());
                }

                int[] arr3 = new int[n];
                System.out.println("\nЗаполнение массива №3: ");
                for (int i = 0; i < n; i++) {
                    System.out.print("Введите " + (i + 1) + " элемент: ");
                    arr3[i] = check.CheckIntWithNegative(scanner.nextLine());
                }

                List<int[]> arrs = Arrays.asList(arr1,arr2,arr3);
                List<Integer> arr = Metod.transform(arrs, a -> Arrays.stream(a).max().getAsInt());
                System.out.println("Максиммумы из введенных массивов: " + arr);
            }
            case 5 -> {
                System.out.print("Задание №3.2\n");
                Metod2 Metod = new Metod2();

                List<String> str = Arrays.asList("qwerty", "asdfg", "zx");
                List<String> str2 = Metod.transform(str, s -> s.length() >= 3);
                System.out.println("Длины строк больше 3: " + str2);

                List<Integer> int1 = Arrays.asList(1,-3,7);
                List<Integer> int2 = Metod.transform(int1, s -> s > 0);
                System.out.println("Положительные числа: " + int2);

                System.out.print("По сколько элементов в каждом массиве: ");
                int n = check.CheckInt(scanner.nextLine());

                int[] arr1 = new int[n];
                System.out.println("\nЗаполнение массива №1: ");
                for (int i = 0; i < n; i++) {
                    System.out.print("Введите " + (i + 1) + " элемент: ");
                    arr1[i] = check.CheckIntWithNegative(scanner.nextLine());
                }

                int[] arr2 = new int[n];
                System.out.println("\nЗаполнение массива №2: ");
                for (int i = 0; i < n; i++) {
                    System.out.print("Введите " + (i + 1) + " элемент: ");
                    arr2[i] = check.CheckIntWithNegative(scanner.nextLine());
                }

                int[] arr3 = new int[n];
                System.out.println("\nЗаполнение массива №3: ");
                for (int i = 0; i < n; i++) {
                    System.out.print("Введите " + (i + 1) + " элемент: ");
                    arr3[i] = check.CheckIntWithNegative(scanner.nextLine());
                }

                List<int[]> arrs = Arrays.asList(arr1,arr2,arr3);
                List<int[]> arr = Metod.transform(arrs, a -> Arrays.stream(a).noneMatch(x -> x > 0));
                System.out.println("Маccивы без положительных чисел: ");

                // for (int i = 0; i < arr.length; i++) {
                //     for(int j = 0; j < arr[i].length; j++) {
                //         System.out.println(arr[i][j]);
                //     }
                // }

                for (int[] a : arr) {
                    System.out.print("{");
                    for (int num = 0; num < a.length; num++) {
                        if (num != a.length-1) {
                            System.out.print(a[num] + " ; ");
                        } 
                        else {
                            System.out.print(a[num]);
                        }
                    }
                    System.out.println("}");
                }
            }
            case 6 -> {
                System.out.print("Задание №3.3\n");
                Metod3 Metod = new Metod3();

                List<String> str = Arrays.asList("qwerty", "asdfg", "zx");
                String str2 = Metod.transform(str, (a,b) -> a + b, "");
                System.out.println("Конкатенация строк: " + str2);

                List<Integer> int1 = Arrays.asList(1,-3,7);
                Integer int2 = Metod.transform(int1, (a,b) -> a + b, 0);
                System.out.println("Сумма чисел: " + int2);

                System.out.print("По сколько элементов в каждом массиве: ");
                int n = check.CheckInt(scanner.nextLine());
                System.out.print("Cколько всего списков: ");
                int m = check.CheckInt(scanner.nextLine());

                List<List<Integer>> arrs = new ArrayList<>();
                
                for (int i = 0; i < m; i++) {
                    List<Integer> arr = new ArrayList<>();
                    for (int j = 0; j < n; j++) {
                        arr.add(0);
                    }
                    arrs.add(arr);
                }

                Integer res = arrs.stream().mapToInt(List::size).sum();
                System.out.println("Количество всех элементов: " + res);
            }
            case 7 -> {
                System.out.print("Задание №3.4\n");
                Metod4 Metod = new Metod4();

                List<Integer> num = Arrays.asList(1,-3,7);

                List<Integer> num1 = Metod.collect(num, () -> new ArrayList<Integer>(), (list, a) -> { if(a > 0) { list.add(a);}});
                List<Integer> num2 = Metod.collect(num, () -> new ArrayList<Integer>(), (list, a) -> { if(a < 0) { list.add(a);}});
                System.out.println("Положительные числа: " + num1 + "\nОтрицательные числа: " + num2);

                List<Group> str1 = Arrays.asList(
                    new Group("qwerty"),
                    new Group("asdfg"),
                    new Group("zx"),
                    new Group("qw")
                );

                List<Group> len = Metod.collect(
                    str1,
                    ArrayList::new,
                    (list, g) -> {
                        if (g.getLength() > 2) {
                            list.add(g);
                        }
                    }
                );

                List<Group> len1 = Metod.collect(
                    str1,
                    ArrayList::new,
                    (list, g) -> {
                        if (g.getLength() <= 2) {
                            list.add(g);
                        }
                    }
                );

                System.out.println("Группы слов: №1 - " + len + " ; №2 - " + len1);
                
                List<String> str = Arrays.asList("qwerty", "asdfg", "qwerty", "qw");
    
                Set<String> str2 = Metod.collect(str, () -> new HashSet<String>(), (set, element) -> set.add(element));
                System.out.println("Неповторяющиеся строки: " + str2);
            }
        }
    }
}