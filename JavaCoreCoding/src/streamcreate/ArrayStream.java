package streamcreate;

import java.util.Arrays;
import java.util.stream.Stream;

public class ArrayStream {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String[] array = {"a1","a2","a3"};
		Stream<String> stream=Arrays.stream(array);
	}

}
