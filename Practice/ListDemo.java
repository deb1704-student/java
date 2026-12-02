package Practice;
import java.util.*;
public class ListDemo {

    static void populateList(Scanner sc, ArrayList<Integer> al){
        String line = sc.nextLine();
        Scanner lineScanner = new Scanner(line);
        while(lineScanner.hasNextInt()){
            al.add(lineScanner.nextInt());
        }
        lineScanner.close();
    }

    static void displayList(String name, ArrayList<Integer> al){
        Iterator<Integer> itr = al.iterator();
        while(itr.hasNext()){
            System.out.print(itr.next() + " ");
        }
        System.out.println();
    }

    static void sortListDesc(ArrayList<Integer> al){
        al.sort(Comparator.reverseOrder());
    }

    static int binSearch(ArrayList<Integer> al, int key){
        int index= Collections.binarySearch(al,key,Collections.reverseOrder());
        return index;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int key,index;

        ArrayList<Integer> al = new ArrayList<>();

        populateList(sc,al);

        displayList("Original List",al);

        sortListDesc(al);
        displayList("Sorted List",al);

        key = sc.nextInt();
        index = binSearch(al,key);
        if(index>=0){
            System.out.println(key + " found at index " + index);
        }
        else{
            System.out.println(key + " not found");
        }
    }
}
