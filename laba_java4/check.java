import java.util.Scanner;

public class check {
    public static double CheckDouble(String var0) {
      int var1 = 0;
      int var2 = 0;

      for(int var3 = 0; var3 < var0.length(); ++var3) {
         if (Character.isDigit(var0.charAt(var3))) {
            ++var1;
         }

         if (var0.charAt(var3) == '.') {
            ++var2;
         }
      }

      if ((var2 != 1 || var1 != var0.length() - 1) && (var2 != 0 || var1 != var0.length()) && (var2 != 1 || var1 != var0.length() - 2 || var0.charAt(0) != '-') && (var0.charAt(0) != '-' || var1 != var0.length() - 1)) {
         System.out.print("Ошибка ввода! Искусственый ввод 3.14\n");
         return 3.14;
      } else {
         return Double.parseDouble(var0);
      }
   }

   public static int CheckInt(String var0) {
      int var1 = 0;

      for(int var2 = 0; var2 < var0.length(); ++var2) {
         if (Character.isDigit(var0.charAt(var2))) {
            ++var1;
         }
      }

      if (var1 == var0.length()) {
         return Integer.parseInt(var0);
      } else {
         System.out.print("Ошибка ввода! Искусственый ввод 1\n");
         return 1;
      }
   }

   public static long CheckLong(String var0) {
      int var1 = 0;

      for(int var2 = 0; var2 < var0.length(); ++var2) {
         if (Character.isDigit(var0.charAt(var2))) {
            ++var1;
         }
      }

      if (var1 == var0.length()) {
         return Long.parseLong(var0);
      } else {
         System.out.print("Ошибка ввода! Искусственый ввод 1\n");
         return 1L;
      }
   }

   public static int CheckIntWithNegative(String var0) {
      int var1 = 0;

      for(int var2 = 0; var2 < var0.length(); ++var2) {
         if (Character.isDigit(var0.charAt(var2))) {
            ++var1;
         }
      }

      if (var1 != var0.length() && (var1 != var0.length() - 1 || var0.charAt(0) != '-')) {
         System.out.print("Ошибка ввода! Искусственый ввод 1\n");
         return 1;
      } else {
         return Integer.parseInt(var0);
      }
   }

   public static boolean CheckStr(String var0) {
      int var1 = 0;

      for(int var2 = 0; var2 < var0.length(); ++var2) {
         if (Character.isDigit(var0.charAt(var2))) {
            ++var1;
         }
      }

      return var1 == 0;
   }

   public static String CheckString(String var0) {
      boolean var1 = CheckStr(var0);

      while(!var1) {
         System.out.print("Ошибка ввода! Повторите ещё раз: ");
         Scanner var2 = new Scanner(System.in);
         var0 = var2.next();
         var1 = CheckStr(var0);
         var2.nextLine();
      }

      return var0;
   }
}
