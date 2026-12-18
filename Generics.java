public class Generics {
    public static <E> void display(E[] lists) {
        for (E list : lists) {
            System.out.println(list);
        }
    }

    public static void main(String[] args) {
        GenericsClass<Integer> g1 = new GenericsClass<Integer>(3);
        System.out.println("generic class test");
        System.out.println(g1.get());
        Integer[] intArray = { 10, 20, 30, 40, 50 };
        Character[] charArray = { 'a', 'd', 'f' };
        System.out.println("generic method test");
        display(intArray);
        display(charArray);

    }
}

class GenericsClass<E> {
    E obj;

    public GenericsClass(E obj) {
        this.obj = obj;
    }

    public E get() {
        return obj;
    }
}