package tugas6;

public class DataMixed {

    public static void main(String[]args){

        Object[] data = {19, 0.2, 'C', "Java", true};

        System.out.println("Isi array data campuran:");
        for (Object d : data) {
            System.out.println(d);
        }
    }
}
