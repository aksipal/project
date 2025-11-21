import Link from "next/link";

interface HomeProps {
  searchParams?: {
    registered?: string;
  };
}

export default function Home({ searchParams }: HomeProps = {}) {
  const isRegistered = searchParams?.registered === "true";

  return (
    <div className="min-h-screen bg-gradient-to-br from-gray-50 to-gray-100 dark:from-gray-900 dark:to-gray-800">
      <div className="container mx-auto px-4 py-16">
        <div className="max-w-4xl mx-auto text-center">
          <h1 className="text-5xl font-bold text-gray-900 dark:text-white mb-6">
            Welcome to Platform
          </h1>
          <p className="text-xl text-gray-600 dark:text-gray-300 mb-12">
            Modern web application with modular monolith architecture
          </p>

          {isRegistered && (
            <div className="max-w-md mx-auto mb-8 p-4 bg-green-50 dark:bg-green-900/20 border border-green-200 dark:border-green-800 rounded-lg">
              <p className="text-green-800 dark:text-green-200">
                ✅ Registration successful! You can now login.
              </p>
            </div>
          )}
          
          <div className="flex gap-4 justify-center">
            <Link
              href="/register"
              className="px-6 py-3 bg-blue-600 text-white rounded-lg hover:bg-blue-700 transition-colors font-medium"
            >
              Register
            </Link>
            <Link
              href="/login"
              className="px-6 py-3 bg-gray-600 text-white rounded-lg hover:bg-gray-700 transition-colors font-medium"
            >
              Login
            </Link>
          </div>
        </div>
      </div>
    </div>
  );
}

