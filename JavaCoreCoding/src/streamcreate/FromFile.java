package streamcreate;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

public class FromFile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Stream<String> stream=Files.lines(Paths.get("W:\\Job_training\\Spring+Notes\\AOP Introduction.txt"));
			stream.forEach(System.out::println);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
