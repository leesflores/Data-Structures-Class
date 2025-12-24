import bridges.base.ColorGrid;
import bridges.base.Color;


public class Scene {

	private Color backgroundColor;
	LinkedList<Mark> arrayMarks;

    /* Creates a Scene with a maximum capacity of Marks and
	   with a background color.
	   maxMarks: the maximum capacity of Marks
	   backgroundColor: the background color of this Scene
     */
	public Scene(Color background) {
		backgroundColor = background;
		arrayMarks = new LinkedList<>();
	}

	// returns true if the Scene has no room for additional Marks
	//private boolean isFull() {}

	/* Adds a Mark to this Scene. When drawn, the Mark
	   will appear on top of the background and previously added Marks
	   m: the Mark to add
	 */
	public void addMark(Mark m) {
		//if (isFull()) throw new IllegalStateException("No room to add more Marks");
		arrayMarks.add(m);
	}

	/*
	Helper method: deletes the Mark at an index.
	If no Marks have been previously deleted, the method
	deletes the ith Mark that was added (0 based).
	i: the index
	 */
	protected void deleteMark(int index) {
		arrayMarks.remove(index);
	}



	/*
	Deletes all Marks from this Scene that
	have a given Color
	c: the Color
	 */
	public void deleteMarksByColor(Color c) {
		for(int i = 0; i < arrayMarks.size(); i++) {
			if(arrayMarks.get(i).isColor(c)){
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

		for (int i = 0; i < arrayMarks.size(); i++)  {
			arrayMarks.get(i).draw(cg);
		}
	}
};
