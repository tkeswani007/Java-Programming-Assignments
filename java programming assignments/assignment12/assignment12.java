public class assignment12

 { 
    void insertionSort()
    { int arr[] = {100,2, 131, 14, 62 , 76, 81, 91,55, 34 };
    System.out.println("\n\nInsertion Sorting-- \n");
    System.out.println("\n\nBefore Sorting Array Elements are-- \n");
    for(int i = 0 ; i < arr.length; i++) 
        System.out.print(arr[i] + " "); 
        for(int i = 0 ; i < arr.length; i++){ 
        int t2 = arr[i]; 
        for(int j = i , t; j > 0 ; j--)
        { if( t2 < arr[j -1]){ 
        t = arr[j - 1]; 
        arr[j-1] = arr[j]; 
        arr[j] = t;
        }
        }
        }
System.out.println("\n\n After Sorting Array Elements are --\n");
for(int i = 0 ; i < arr.length; i++)
System.out.print(arr[i] + " ");
}
void bubbleSort()
{ int arr[] = {100,2, 131, 14, 62 , 76, 81, 91,55, 34 }; 
System.out.println("\n\n Bubble Sorting-- \n"); 
System.out.println("\n\n Before Sorting Array Elements are-- \n"); 
for(int i = 0 ; i < arr.length; i++) System.out.print(arr[i] + " "); 
for(int i = 0 ; i < arr.length; i++){ int t2 = arr[i]; 
for(int j = i , t; j > 0 ; j--){ if( t2 < arr[j -1])
{ t = arr[j - 1]; arr[j-1] = arr[j]; arr[j] = t;
}
}
}
System.out.println("\n\n After Sorting Array Elements are --\n"); 
for( int i = 0 ; i < arr.length; i++){
System.out.print(arr[i] + " ");
}
}
void selectionSort(){
    
}

public static void main(String args[]){ 
assignment12 s = new assignment12();
s.insertionSort();
s.bubbleSort();
}
}