package lv.ailab.lvtb.universalizer.pml;

public enum LvtbFormChange
{
	INSERT("insert"),
	//NUM_NORMALIZATION("num_normalization"),
	PUNCT("punct"),
	SPACING("spacing"),
	SPELL("spell"),
	UNION("union");

	final String strRep;

	LvtbFormChange(String strRep)
	{
		this.strRep = strRep;
	}
	public String toString()
	{
		return strRep;
	}
	public static LvtbFormChange fromString(String value)
	{
		if (value == null) return null;
		return switch (value) {
			case "insert" -> INSERT;
			case "punct" -> PUNCT;
			case "spacing" -> SPACING;
			case "spell" -> SPELL;
			case "union" -> UNION;
			default -> null;
		};
	}
}
