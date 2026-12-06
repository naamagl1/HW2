package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;

	private Collectible[] collectibles;
	private int stored;

	public NaiveInventory() {
		this.collectibles = new Collectible[INITIAL_CAPACITY];
		this.stored = 0;
	}

	@Override
	public void collect(Collectible collectible) {
		if (stored == collectibles.length) {
			Collectible[] newCollectibles = new Collectible[collectibles.length * 2];
			for (int i = 0; i < collectibles.length; i++) {
				newCollectibles[i] = collectibles[i];
			}
			collectibles = newCollectibles;

		}
		collectibles[stored] = collectible;
		stored++;

	}

	@Override
	public float getTotalWeight() {
		float sum = 0;
		for (int i = 0; i < stored; i++) {
			sum += collectibles[i].getWeight();
		}

		return sum;
	}

	@Override
	public int getCurrentCount() {
		return stored;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		
		return collectibles;
	}
}
