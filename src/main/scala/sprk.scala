object sprk {

  val sc=new SparkContext("local[4]","spark-program")

  val rdd1=sc.textFile("C:/Users/Karthik Kondpak/Desktop/vinay.txt")

  val rdd2=rdd1.flatMap(x=>x.split(" "))

  val rdd3=rdd2.map(x=>(x,1))

  val rdd4=rdd3.reduceByKey((x,y)=>x+y)

  val rdd5=rdd4.collect()

  rdd5.foreach(println)



  scala.io.StdIn.readInt()

}
