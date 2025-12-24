
import bridges.base.ColorGrid;
import bridges.base.Color;


public class Scene {

	private Color backgroundColor;
	private int maxMarks;
	int size;
	Mark[] arrayMarks;

    /* Creates a Scene with a maximum capacity of Marks and
	   with a background color.
	   maxMarks: the maximum capacity of Marks
	   backgroundColor: the background color of this Scene
     */
	public Scene(int max, Color background) {
		backgroundColor = background;
		maxMarks = max;
		size = 0;
		arrayMarks = new Mark[size];
	}

	// returns true if the Scene has no room for additional Marks
	private boolean isFull() {
		return size == maxMarks;
	}

	/* Adds a Mark to this Scene. When drawn, the Mark
	   will appear on top of the background and previously added Marks
	   m: the Mark to add
	 */
	public void addMark(Mark m) {
		if (isFull()) throw new IllegalStateException("No room to add more Marks");

		size ++;
		Mark[] newArray = new Mark[size];
		for (int i = 0; i < arrayMarks.length; i++) {
			newArray[i] = arrayMarks[i];
		}
		newArray[newArray.length-1] = m;

		arrayMarks = newArray;
	}

	/*
	Helper method: deletes the Mark at an index.
	If no Marks have been previously deleted, the method
	deletes the ith Mark that was added (0 based).
	i: the index
	 */
	protected void deleteMark(int index) {
		size --;
		Mark[] newArray = new Mark[size];

		int newArray_index = 0;
		int arrayMarks_index = 0;
		while(newArray_index < newArray.length) {
			if(arrayMarks_index==index) {
				arrayMarks_index ++;
			} else {
				newArray[newArray_index] = arrayMarks[arrayMarks_index];
				newArray_index++;
				arrayMarks_index++;
			}
		}
		arrayMarks = newArray;
	}

	/*
	Deletes all Marks from this Scene that
	have a given Color
	c: the Color
	 */
	public void deleteMarksByColor(Color c) {
		for(int i = 0; i < arrayMarks.length; i++) {
			if(arrayMarks[i].isColor(c)){
				deleteMark(i);
			}
		}
	}

	/* draws the Marks in this Scene over a background color
	   onto a ColorGrid. Marks will appear on top of the
	   background, and Marks will overlap other Marks if
	   they were added by a more recent call to addMark.
	   cg: the ColorGrid to draw on
	 */
	public void draw(ColorGrid cg) {
		for (int i = 0; i < cg.getHeight(); i++) {
			HorizontalLine line = new HorizontalLine(0,cg.getWidth()-1,i,backgroundColor);
			line.draw(cg);
		}

		for (int i = 0; i < arrayMarks.length; i++)  {
			arrayMarks[i].draw(cg);
		}
	}
};
