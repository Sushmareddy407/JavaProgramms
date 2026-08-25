package com.Memorymanagement;

public class JVMJDKJREPractice {

	public static void main(String[] args) {
		//JDk --Java Development kit
		//JRE -- Java Runtime Environment
		//JVM --Java virtual macjhine
		
		//explicit ga JVM ni matreme install cheyalemu..no use
		//we can install JDK and JRE explicitly
		
		//JDK(.java)
		//JDK lo bin and jre undi....
		//bin open cheste..javac command undi
		//evi anni java program ni develop chyadniiki use chestamu
		//development tools(jdk lo unna bin folder lo tools untai) +jre
		
		//path enduku set chetsmu ante...java compile chese software jdk lo unna bin lo unatdi..adi vetukokunda direct path lo check chesukuntadi
		
		
		//JRE(Runtime tools +libraries).class
		//jre lo bin undi kani javac ledu adi only jdk lo unatdi
		//jre lo lib folder undi..andulo rt.jar undi adi important
		//execution kavadaniki kavalisina runtime environment antha jre lo untadi
		
		
		//JVM(machine understandable code)
		//class loader subsystem
		//Runtime data areas
		//execution engine
		//native libraries
		
		//jre lo unna tools use chesukoni programi ni jvm ki este adi ,mottam execution process chestundhi
		

		//.class file  class loader susystem ki estam
		//andulo loading,linkinhg,initialization
		//loading 3 types   1.bootstrap  2.extension 3 application
		//bbotastrap  rt.jar ni load chetundhi
		//extension ..jre lo lib lo ext unatdi adi load cheyandiki
		//application....aditional libaries ni load cheyadaniki..application class path lo unna libaries
		
		
		//linking  1.verify  2 prepare 3 resolve 
		//verify..lo bytecode verifier undi adi..class file ni read chetundhi..means manam echina class file manchdena kada nai
		//prepare...lo static variables use cheste..daniki deafult values tho create chetai
		//resolve byte code lo constant pool undi andulomunna symbolic references ni replace chesi runtime conatsnt pool lo peduthundhi
		
		//initialisation 
		//lo prepare lo unna defalut values ni replace chesi original values assign chesti
		
		
		
		//execution engine
		
		//interpeter...byte code ni system artam ayyae laga convert chetundhi..with the help of native method interface and native method library
		
		//jit compiler...same lines munde identify chesi interpeter ki estundhi
		
	}

}
