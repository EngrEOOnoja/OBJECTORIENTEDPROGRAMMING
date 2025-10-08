import java.util.Arrays;
public class MagicSquare{

	public static void main(String[] args){
		int [][] array = { {2,2}, {2,2} };
			boolean result = arraySum(array);
			System.out.print(result);
			}


public static boolean arraySum(int [][] array){
	int size = array.length;
	int magicSum = 0;
	
	for(int dev = 0; dev < size; dev++) magicSum += array[0][dev];
	
	int dag1 = 0, dag2 = 0;
	
	for(int index = 0; index < size; index++){
		int sum = 0, sum1 = 0;
		
		for(int count = 0; count < size; count++){
		 	sum += array[index][count];
		 	sum1 += array[count][index];
			}	
			if (sum != magicSum || sum1 != magicSum )	return false;

			dag1 += array[index][index];
			dag2 += array[index][size - 1 - index];
		}
			return dag1 == magicSum && dag2 == magicSum;	
				
	}

}














/*

import java.util.Arrays;

public class MagicSquare {
    public static void main(String[] args) {
        int[][] array = {
            {2, 3, 4},
            {1, 5, 7},
            {4, 6, 8}
        };
        int[] result = arraySum(array);
        System.out.print(Arrays.toString(result));
    }

    public static int[] arraySum(int[][] array) {
        int size = array.length;
        int[] rowSums = new int[size];
        int[] colSums = new int[size];

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                rowSums[i] += array[i][j];
                colSums[j] += array[i][j];
            }
        }

        int[] result = new int[size * 2];
        System.arraycopy(rowSums, 0, result, 0, size);
        System.arraycopy(colSums, 0, result, size, size);
        return result;
    }
}


*/

