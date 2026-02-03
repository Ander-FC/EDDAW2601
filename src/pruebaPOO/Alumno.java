package pruebaPOO;

/**
 * @author Ander
 */
public class Alumno {
	private int codAlumno;
	private String dniAlumno, Nombre, Apellidos;
	private double cuota;
	private boolean becado;
	private Curso cursoMatriculado;
	//constructor
	public Alumno(int codAlumno, String dniAlumno, String nombre, String apellidos, double cuota, boolean becado,
			Curso cursoMatriculado) {
		super();
		this.codAlumno = codAlumno;
		this.dniAlumno = dniAlumno;
		Nombre = nombre;
		Apellidos = apellidos;
		this.becado = becado;
		this.cursoMatriculado = cursoMatriculado;
		this.cuota = cuota;
	}

	public int getCodAlumno() {
		return codAlumno;
	}

	public void setCodAlumno(int codAlumno) {
		this.codAlumno = codAlumno;
	}

	public String getDniAlumno() {
		return dniAlumno;
	}

	public void setDniAlumno(String dniAlumno) {
		this.dniAlumno = dniAlumno;
	}

	public String getNombre() {
		return Nombre;
	}

	public void setNombre(String nombre) {
		Nombre = nombre;
	}

	public String getApellidos() {
		return Apellidos;
	}

	public void setApellidos(String apellidos) {
		Apellidos = apellidos;
	}

	public double getCuota() {
		return cuota;
	}

	public void setCuota(double cuota) {
		this.cuota = cuota;
	}

	public boolean isBecado() {
		return becado;
	}

	public void setBecado(boolean becado) {
		this.becado = becado;
	}

	public Curso getCursoMatriculado() {
		return cursoMatriculado;
	}

	public void setCursoMatriculado(Curso cursoMatriculado) {
		this.cursoMatriculado = cursoMatriculado;
	}

	@Override
	public String toString() {
		return "Alumno [codAlumno=" + codAlumno + ", dniAlumno=" + dniAlumno + ", Nombre=" + Nombre + ", Apellidos="
				+ Apellidos + ", cuota=" + cuota + ", becado=" + becado + ", cursoMatriculado=" + cursoMatriculado
				+ "]";
	}
	
	
	
}
