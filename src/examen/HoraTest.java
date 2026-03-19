package examen;

import static org.junit.Assert.assertFalse;

import org.junit.Test;

class HoraTest {
	@Test
	void CP1(){
		assertFalse(Hora.validarHora(10,10,-5));
	}
	@Test
	void CP2(){
		assertFalse(Hora.validarHora(10,-10,5));
	}
	@Test
	void CP3(){
		assertFalse(Hora.validarHora(-10,10,5));
	}
	@Test
	void CP4(){
		assertFalse(Hora.validarHora(10,10,25));
	}
}