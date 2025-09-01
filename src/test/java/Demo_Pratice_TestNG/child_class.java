package Demo_Pratice_TestNG;

import org.jspecify.annotations.Nullable;
import org.testng.Assert;
import org.testng.annotations.Test;




public class child_class {
	public class FbTest extends baseClass{
		@Test
		public void fbTitle()
		{
			@Nullable
			String actualtitle = driver.getTitle();
			System.out.println(actualtitle);
			String expectedTitle = "Facebook – log in or sign up";
			Assert.assertEquals(actualtitle, expectedTitle);
		}

	}


}
