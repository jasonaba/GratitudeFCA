
public class GratitudePrompts {

	public static void main(String[] args) {
		//Create Prompts to spark thought
		
		String[] prompts = {
				"Who is someone outside of your family you are grateful for?",
				"What is one hard moment that happened to you which you are now grateful for?",
				"What is a 'cliché' thing you are thankful for, but you genuinely mean it?",
				"What is one thing you look forward to each week?",
				"Who is one coach/teacher that has been amazing to you?",
				"What is a specific memory from this past year that you thank God for?",
				"What is a random, tiny thing (like your pet goldfish) that brings you joy?"
		};
		
		//Choose a random prompt
		int randomIndex = (int)(Math.random()*prompts.length);
		
		System.out.println("---------------------------");
		System.out.println();
		System.out.println("Your Gratitude Prompt:");
		System.out.println();
		System.out.println("---------------------------");
		System.out.println();
		System.out.println(prompts[randomIndex]);
		System.out.println();
		System.out.println("---------------------------");
	}

}
