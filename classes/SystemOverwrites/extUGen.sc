+ UGen {
	thresh2 { |thresh, adverb|
		^this * (this.abs >= thresh)
	}
}
