package streamcreate;

import java.util.Arrays;
import java.util.Collection;
import java.util.stream.Stream;

public class FromCollection {

	public static void main(String[] args) {
		Collection<String> collection= Arrays.asList("a1","a2","a3");
		Stream<String> s=collection.stream();
	}

}
