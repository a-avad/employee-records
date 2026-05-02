import java.util.Scanner;

public class EmployeeHeap {
    int id;
    float rate;

    Employee(int id, float rate)
    {
        this.id = id;
        this.rate = rate;
    }

    @Override
    public String toString()
    {
        return "Employee Id Number: " + id + " Rate: " + Math.round(rate * 100.0) / 100.0;
    }

    static Employee[] heap = new Employee[100];
    static int size = 0;

    static int parent(int i){ return (i-1)/2;}
    static int left(int i){ return 2 * i + 1;}
    static int right(int i){ return 2 * i + 2;}

    static void swap (Employee[] arr, int i, int j)
    {
        Employee temp = arr[i]; 
        arr[i] = arr[j];
        arr[j] = temp;
    }

    static void insert(Employee e)
    {
        heap[size] = e;
        int i = size++;
        while (i > 0 && heap[parent(i)].id < heap[i].id) {
            swap(heap, i, parent(i));
            i = parent(i);
        }
    }

    

}