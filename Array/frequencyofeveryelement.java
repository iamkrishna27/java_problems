package Array;

public class frequencyofeveryelement {
    public static void main (String[] args){
        int [] arr = {1,2,3,1,2,3,1,2,2,3,1,2};

        for(int i =0;i < arr.length;i++) {
            boolean alreadySeen = false;
            for (int j = 0; j < i; j++) {
                if (arr[i] == arr[j]) {
                    alreadySeen = true;
                    break;
                }
            }
            if (alreadySeen) {
                continue;
            }
            int count = 0;

            for (int j = 0; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                }
            }
            System.out.println(arr[i] + " -> " + count);
        }
        }

    }
