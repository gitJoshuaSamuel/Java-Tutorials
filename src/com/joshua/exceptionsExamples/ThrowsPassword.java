package com.joshua.exceptionsExamples;

import java.io.IOException;

public class ThrowsPassword {
	public void PasswordMismatch() throws IOException {
		throw new IOException("Password is mismatched");
	}
	public void PasswordDoesNotExist() throws IOException {
		throw new IOException("Password Does not Exist");
	}
}
