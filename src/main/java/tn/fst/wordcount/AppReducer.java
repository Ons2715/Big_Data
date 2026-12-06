package tn.fst.wordcount;

import org.apache.hadoop. io.IntWritable;
import org.apache.hadoop. io. Text;
import org.apache.hadoop.mapreduce.Reducer;
import java. io. IOException;
import java. util. Iterator;
public class AppReducer extends Reducer<Text, Iterable<IntWritable>, Text, IntWritable> {
    protected void reduce(Text word, Iterable<Iterable<IntWritable>> value, Context context) throws
            IOException, InterruptedException {
        Iterator iterator = value.iterator();
        int count = 0;
        while (iterator.hasNext()) {
            IntWritable i = (IntWritable) iterator.next();
            count += i.get(); // count++;
        }
        context.write(word, new IntWritable(count));
    }}