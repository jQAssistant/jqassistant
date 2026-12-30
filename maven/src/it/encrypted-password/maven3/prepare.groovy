username = 'it-user'
// must match the encrypted password in settings-encrypted.xml
password = 'maven3-secret'
evaluate(new File(sharedDirectory, 'authenticated-repository.groovy'))
return true
