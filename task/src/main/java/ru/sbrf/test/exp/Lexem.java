package ru.sbrf.test.exp;

public enum Lexem {
	NUMBER{
		@Override
		public boolean isFit(TextDriver textDriver) {

			return '0' <= textDriver.getCh() && textDriver.getCh() <= '9';
		}

		@Override
		public String parse(TextDriver textDriver) {
			var stringBuilder = new StringBuilder();
			while ('0' <= textDriver.getCh() && textDriver.getCh() <= '9') {
				stringBuilder.append(textDriver.getCh());
				textDriver.nextChar();
			}
			return stringBuilder.toString();
		}
	},
	PLUS {
		@Override public boolean isFit(TextDriver textDriver) {
			return textDriver.getCh() == '+';
		}
	},
	MINUS {
		@Override public boolean isFit(TextDriver textDriver) {
			return textDriver.getCh() == '-';
		}
	},
	MULTIPLY {
		@Override public boolean isFit(TextDriver textDriver) {
			return textDriver.getCh() == '*';
		}
	},
	DIVIDE {
		@Override public boolean isFit(TextDriver textDriver) {
			return textDriver.getCh() == '/';
		}
	},
	OPEN_BRACKET {
		@Override public boolean isFit(TextDriver textDriver) {
			return textDriver.getCh() == '(';
		}
	},
	CLOSE_BRACKET {
		@Override public boolean isFit(TextDriver textDriver) {
			return textDriver.getCh() == ')';
		}
	},
	EOT {
		@Override
		public boolean isFit(TextDriver textDriver) {
			return textDriver.getCh() == TextDriver.END_OF_TEXT;
		}

		@Override public String parse(TextDriver textDriver) {
			return "";
		}
	};

	public abstract boolean isFit(TextDriver textDriver);

	public String parse(TextDriver textDriver) {
		var ch = textDriver.getCh();
		textDriver.nextChar();
		return Character.toString(ch);
	}
}
