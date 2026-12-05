import java.util.regex.Pattern;
class Solution {
    public List<String> splitWordsBySeparator(List<String> words, char separator) {
        ArrayList<String> ans=new ArrayList<>();
        for(int i=0;i<words.size();i++){
            String[] parts=words.get(i).split(Pattern.quote(String.valueOf(separator)));
            for(int j=0;j<parts.length;j++){
                if(!parts[j].isEmpty()){
                    ans.add(parts[j]);
                }
            }
        }
        return ans;
    }
}