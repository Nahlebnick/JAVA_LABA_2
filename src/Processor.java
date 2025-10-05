import java.util.*;
public class Processor
{
	public static String process(String line, String seps)
	{   
        //---------------------------------------
		String[] lexems = splitString(line, seps);		
			
		List<String> hexTokens = new ArrayList<>();
		List<String> nonHex = new ArrayList<>();
        List<Integer> hexValues = new ArrayList<>();
        String pattern = "^[0-9a-fA-F]+$";
        
        for (String lex : lexems)
        {
            Integer parsed = parseInteger(lex, pattern);
            if (parsed != null) {
                hexTokens.add(lex);
                hexValues.add(parsed);
            } else {
                nonHex.add(lex);
            }
        }
        
        List<String> timeTokens = new ArrayList<>();
        pattern = "^\\d{2}-\\d{2}-\\d{2}$";
        for (String lex : nonHex)
        {
        	Integer parsed = parseTime(lex, pattern);
            if (parsed != null) {
                timeTokens.add(lex);
            }
        }
        
        
        //---------------------------------------
        //Report
        StringBuilder report = new StringBuilder();
        
        report.append("Разбитые лексемы (").append(lexems.length).append("): ");
		int i = 0;
		while (i < lexems.length)
		{
			report.append(lexems[i++]).append(" ");
		}	
        
        report.append("Исходная строка: ").append(String.format("%s", line)).append(System.lineSeparator());
        if (line.length() > 0)
        {
            report.append("Первый символ (charAt(0)): ").append(line.charAt(0)).append(System.lineSeparator());
        }
        
        report.append("Числа в шестнадцатиричной системе исчисления:\n");
        report.append(hexTokens).append("\n\n");

        report.append("Нечисловые лексемы:\n");
        report.append(nonHex).append("\n\n");
        
		return report.toString();
	}
	
	public static String[] splitString(String line, String seps)
	{
		StringTokenizer st = new StringTokenizer(line, seps);
        String[] s = new String[st.countTokens()];
        int i = 0;
        while (st.hasMoreTokens()) {
            s[i++] = st.nextToken();
        }
        return s;
    }
	
	public static Integer parseInteger(String lex, String pattern)
	{
		if (!lex.matches(pattern)) return null;

        try {
            int value = Integer.parseInt(lex, 16);
            return value;
        } catch (NumberFormatException ex) {
            return null;
        }
	}
	
	public static Integer parseTime(String lex, String pattern)
	{
		if (!lex.matches(pattern)) return null;

        try {
            int value = Integer.parseInt(lex, 16);
            return value;
        } catch (NumberFormatException ex) {
            return null;
        }
	}

}
