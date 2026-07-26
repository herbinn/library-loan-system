package entities;

import java.text.SimpleDateFormat;
import java.util.Date;

import entities.enums.Status;

public class Reader {
	
		private String name;
		private String email;
		private Date birthDate;
		private Status status;
		
		private static SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		
		public Reader(){
			
		}

		public Reader(String name, String email, Date birthDate, Status status) {
			
			this.name = name;
			this.email = email;
			this.birthDate = birthDate;
			this.status = status;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public String getEmail() {
			return email;
		}

		public void setEmail(String email) {
			this.email = email;
		}

		public Date getBirthDate() {
			return birthDate;
		}

		public void setBirthDate(Date birthDate) {
			this.birthDate = birthDate;
		}

		public Status getStatus() {
			return status;
		}

		public void setStatus(Status status) {
			this.status = status;
		}
		@Override
		public String toString() {
			StringBuilder sb = new StringBuilder();
			sb.append("Reader data: \n");
			sb.append(name + ", " + email + ", " + sdf.format(birthDate) +  ".\n");
			return sb.toString();
		}
		
}
