package TreeSet;

public class Isort {

    public static void InsertionSort(int arr[]){
int j;
        for (int i=1; i<arr.length ; i++){
            int temp = arr[i];
            for ( j=i-1; j>=0;j--){
               int  jval= arr[j];
                if (jval>= temp) arr[j+1]= arr[j];
                else{

                    break;
                }
                } arr[j+1]=temp;

            }

        }

    }


